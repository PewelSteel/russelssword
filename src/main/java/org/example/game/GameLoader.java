package org.example.game;

import org.example.database.UserProgressDAO;
import org.example.database.AbilityDAO;
import org.example.database.EnemyDAO;
import org.example.database.ZoneDAO;
import org.example.combat.character;
import org.example.combat.enemy;
import org.example.database.ZoneData;
import org.example.database.ZoneData;

import java.sql.SQLException;
import java.util.Map;
import java.util.HashMap;

public class GameLoader {

    public GameState loadGame(int userId) {

        GameState state = new GameState();
        state.userId = userId;

        // Load current zone
        state.currentZone = UserProgressDAO.getCurrentZone(userId);

        // Load HP and level
        int[] stats = UserProgressDAO.getStats(userId);
        int hp = stats[0];
        int level = stats[1];

        // Load abilities
        Map<String, Integer> abilities = new HashMap<>();
        try {
            abilities = AbilityDAO.getAbilities(userId);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Create player
        state.russel = new character("Russel", hp, level, abilities);

        // Load enemy for this zone
        state.currentEnemy = EnemyDAO.getEnemyByZone(state.currentZone);

        // Load zone metadata
        state.zoneData = ZoneDAO.getZone(state.currentZone);

        return state;
    }
}