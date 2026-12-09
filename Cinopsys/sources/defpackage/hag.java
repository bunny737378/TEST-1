package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hag {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static /* synthetic */ kag a(String str) {
        switch (str.hashCode()) {
            case -1820761141:
                if (str.equals("external")) {
                    return kag.EXTERNAL;
                }
                break;
            case -1523640723:
                if (str.equals("rc_billing")) {
                    return kag.RC_BILLING;
                }
                break;
            case -1414265340:
                if (str.equals("amazon")) {
                    return kag.AMAZON;
                }
                break;
            case -1253268720:
                if (str.equals("galaxy")) {
                    return kag.GALAXY;
                }
                break;
            case -995842198:
                if (str.equals("paddle")) {
                    return kag.PADDLE;
                }
                break;
            case -891985843:
                if (str.equals("stripe")) {
                    return kag.STRIPE;
                }
                break;
            case 564036179:
                if (str.equals("mac_app_store")) {
                    return kag.MAC_APP_STORE;
                }
                break;
            case 756050958:
                if (str.equals("promotional")) {
                    return kag.PROMOTIONAL;
                }
                break;
            case 1842542915:
                if (str.equals("app_store")) {
                    return kag.APP_STORE;
                }
                break;
            case 1925951510:
                if (str.equals("play_store")) {
                    return kag.PLAY_STORE;
                }
                break;
            case 2070440692:
                if (str.equals("test_store")) {
                    return kag.TEST_STORE;
                }
                break;
        }
        return kag.UNKNOWN_STORE;
    }

    public final id7 serializer() {
        return vag.e;
    }
}
