package controller;

import java.util.HashMap;
import java.util.Map;

public class MaFactory {

    private Map<String, Action> maMap;

    public MaFactory() {
        maMap = new HashMap<>();

        maMap.put("/ActionDebut.perform", new ActionDebut());
        maMap.put("/LoginAction.perform", new LoginAction());
        maMap.put("/ActionUn.perform", new ActionUn());
        maMap.put("/LogoutAction.perform", new LogoutAction());
    }

    public Action getAction(String chemin) {
        return maMap.get(chemin);
    }
}