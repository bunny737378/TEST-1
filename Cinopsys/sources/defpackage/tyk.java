package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tyk implements g1l {
    public static final tyk b = new tyk(0);
    public static final tyk c = new tyk(1);
    public static final tyk d = new tyk(2);
    public static final tyk e = new tyk(3);
    public static final tyk f = new tyk(4);
    public static final tyk g = new tyk(5);
    public final /* synthetic */ byte a;

    public /* synthetic */ tyk(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.g1l
    public final boolean a(int i) {
        switch (this.a) {
            case 0:
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                    default:
                        return false;
                }
            case 1:
                return i == 0 || i == 1 || i == 2 || i == 3;
            case 2:
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 3:
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            case 4:
                return i == 0 || i == 1;
            default:
                return i == 0 || i == 1;
        }
    }
}
