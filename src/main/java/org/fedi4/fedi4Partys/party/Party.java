package org.fedi4.fedi4Partys.party;

import org.bukkit.entity.Player;
import org.fedi4.fedi4Partys.util.Timeout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Party {
    private static ArrayList<Party> parties;

    private PartyType partyType;

    private Player owner;

    private HashSet<Player> members = new HashSet<>();
    private HashMap<Player, Timeout> invites = new HashMap<>();

    private Party(Player owner, PartyType partyType) {
        this.owner = owner;
        this.partyType = partyType;

        members.add(owner);
    }
    /// only execute if the owner isn't in another party!
    public static Party create(Player owner, PartyType partyType) {
        Party party = new Party(owner, partyType);
        parties.add(party);
        return party;
    }

    public boolean invite(Player player, long timeoutSecs) {
        if (invites.containsKey(player) & invites.get(player).active()) return false;

        invites.put(player, new Timeout(timeoutSecs));
        return true;
    }

    public boolean forceAddMember(Player player) {
        if (members.contains(player)) {return false;}
        members.add(player);
        return true;
    }

    public boolean addMember(Player player) {
        if (partyType == PartyType.PUBLIC) {
            return forceAddMember(player);
        } else if (partyType == PartyType.PRIVATE) {
            if (invites.containsKey(player)) {
                if (invites.get(player).active()) {
                    return forceAddMember(player);
                } else {
                    return false;
                }
            } else {return false; }
        }
        throw new RuntimeException("THIS SHOULD NEVER HAPPEN");
    }

    public boolean transferOwner(Player newOwner) {
        if (members.contains(newOwner) & newOwner != owner) {
            owner = newOwner;
            return true;
        }
        return false;
    }

    public boolean removePlayer(Player player) {
        if (members.contains(player) & player != owner) {
            members.remove(player);
            return true;
        }
        return false;
    }

    public static HashMap<Player, Party> getAllPlayersInPartys() {
        HashMap<Player, Party> players = new HashMap<>();
        for (Party p: parties) {
            for (Player m: p.getMembers()) {
                players.put(m, p);
            }
        }
        return players;
    }
    public static HashMap<Player, Party> getAllPartyOwners() {
        HashMap<Player, Party> owners = new HashMap<>();
        for (Party p: parties) {
            owners.put(p.getOwner(), p);
        }
        return owners;
    }
    public static HashMap<Player, Party> getAllPendingInvites(){
        return null; //TODO
    }

    public static ArrayList<Party> getAllParties() {
        return parties;
    }

    public PartyType getPartyType() {
        return partyType;
    }

    public Player getOwner() {
        return owner;
    }

    public HashSet<Player> getMembers() {
        return members;
    }
    public HashMap<Player, Timeout> getInvites() {
        return invites;
    }
}
