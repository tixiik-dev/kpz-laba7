package game.login;

import game.common.GameLog;


public class ReconnectHandler {
    private final WorldLoginFacade facade;

    public ReconnectHandler(WorldLoginFacade facade) {
        this.facade = facade;
    }

    public LoginResult handleReconnect(String playerName, String token) {
        GameLog.log("ReconnectHandler", "З'єднання відновлено: перепідключення гравця " + playerName);
        return facade.enterWorld(playerName, token);
    }
}
