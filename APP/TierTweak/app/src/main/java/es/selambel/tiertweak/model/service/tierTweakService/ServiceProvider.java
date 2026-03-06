package es.selambel.tiertweak.model.service.tierTweakService;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/**
 * Actualmente configurado en modo OFFLINE COMPLETO.
 * getService() siempre devuelve LocalTierTweakService.
 *
 * Cuando quieras reactivar el modo online, cambia getService() a:
 *
 *   if (isOnline(context)) {
 *       return new TierTweakService();
 *   } else {
 *       return new LocalTierTweakService(context);
 *   }
 */
public class ServiceProvider {

    private ServiceProvider() {}

    public static ITierTweakService getService(Context context) {
        // MODO OFFLINE: siempre local
        return new LocalTierTweakService(context);

        // MODO HÍBRIDO (descomentar cuando el servidor esté disponible):
        // if (isOnline(context)) {
        //     return new TierTweakService();
        // } else {
        //     return new LocalTierTweakService(context);
        // }
    }

    public static LocalTierTweakService getLocalService(Context context) {
        return new LocalTierTweakService(context);
    }

    public static boolean isOnline(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
    }
}