package com.agrisenegal.agrisenegal_api.auth.services;

import com.agrisenegal.agrisenegal_api.auth.Repository.DiscussionRepository;
import com.agrisenegal.agrisenegal_api.auth.Repository.MessageRepository;
import com.agrisenegal.agrisenegal_api.auth.model.Commande;
import com.agrisenegal.agrisenegal_api.auth.model.Discussion;
import com.agrisenegal.agrisenegal_api.auth.model.Message;
import com.agrisenegal.agrisenegal_api.auth.model.User;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class DiscussionService {

    private final DiscussionRepository discussionRepository;
    private final MessageRepository messageRepository;
    // Supposons que vous avez un service pour récupérer la Commande (non implémenté ici)
    // et l'utilisateur (UserService, également non implémenté ici).
    // private final CommandeService commandeService;
    // private final UserService userService;

    public DiscussionService(DiscussionRepository discussionRepository, MessageRepository messageRepository) {
        this.discussionRepository = discussionRepository;
        this.messageRepository = messageRepository;
    }

    /**
     * Récupère ou crée le fil de discussion pour une commande donnée.
     * @param commande La commande concernée.
     * @return Le fil de discussion existant ou nouvellement créé.
     */
    public Discussion getOrCreateDiscussion(Commande commande) {
        // 1. Tenter de trouver la discussion existante
        Optional<Discussion> existingDiscussion = discussionRepository.findByCommandeId(commande.getId());

        if (existingDiscussion.isPresent()) {
            return existingDiscussion.get();
        } else {
            // 2. Si elle n'existe pas, la créer
            Discussion newDiscussion = new Discussion();
            newDiscussion.setCommande(commande);
            newDiscussion.setDateCreation(Instant.now());
            // Les listes de messages seront initialisées à vide par Lombok/JPA
            return discussionRepository.save(newDiscussion);
        }
    }

    /**
     * Envoie un nouveau message dans le fil de discussion d'une commande.
     * @param commandeId ID de la commande.
     * @param expediteur Utilisateur qui envoie le message.
     * @param contenu Contenu du message.
     * @return Le message envoyé.
     */
    @Transactional
    public Message sendMessage(Long commandeId, User expediteur, String contenu) {
        // 1. Récupérer la Commande (Ici, il faudrait utiliser un CommandeService, on simule)
        // Commande commande = commandeService.getCommandeById(commandeId);
        // Simulation: Vous devrez remplacer ceci par l'appel réel à votre service de commande
        Commande commande = new Commande();
        commande.setId(commandeId);

        Discussion discussion = getOrCreateDiscussion(commande);

        // 2. Créer le nouveau Message
        Message newMessage = new Message();
        newMessage.setDiscussion(discussion);
        newMessage.setExpediteur(expediteur);
        newMessage.setContenu(contenu);
        newMessage.setDateEnvoi(Instant.now());
        newMessage.setEstLu(false); // Il est non lu pour le destinataire

        // 3. Sauvegarder le Message
        Message savedMessage = messageRepository.save(newMessage);

        // 4. Mettre à jour la date du dernier message sur la Discussion
        discussion.setDateDernierMessage(savedMessage.getDateEnvoi());
        discussionRepository.save(discussion);

        return savedMessage;
    }

    /**
     * Récupère tous les messages d'un fil de discussion par ID de commande.
     * @param commandeId ID de la commande.
     * @return Liste des messages, ou liste vide si aucune discussion n'existe.
     */
    public List<Message> getDiscussionHistory(Long commandeId) {
        Optional<Discussion> discussion = discussionRepository.findByCommandeId(commandeId);

        // Retourne les messages triés par date d'envoi (via l'ordre de la liste JPA ou un tri)
        return discussion.map(Discussion::getMessages).orElseGet(List::of);
    }

    // Méthode pour marquer tous les messages d'une discussion comme lus par un utilisateur (Optionnel)
    // @Transactional
    // public void markAsRead(Discussion discussion, User user) {
    //     // Logique pour marquer les messages adressés à l'utilisateur comme lus
    // }
}