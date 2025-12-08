package com.acme.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;
import javax.security.auth.callback.*;
import java.io.IOException;
import java.util.Map;

public class UserTokenPasswordHandler implements CallbackHandler {

    private final Map<String, String> credentials;

    public UserTokenPasswordHandler(Map<String, String> credentials) {
        this.credentials = credentials;
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {

        for (Callback callback : callbacks) {

            if (callback instanceof WSPasswordCallback wsCallback) {

                // Récupération du mot de passe lié au nom d'utilisateur fourni
                String expectedPassword = credentials.get(wsCallback.getIdentifier());

                if (expectedPassword != null) {
                    wsCallback.setPassword(expectedPassword);
                    return; // Valide l'authentification
                }
            }
        }

        throw new UnsupportedCallbackException(callbacks[0], "Aucun utilisateur correspondant trouvé.");
    }
}
