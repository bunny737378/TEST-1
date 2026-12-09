package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z5l implements g1l {
    public static final z5l b = new z5l(0);
    public static final z5l c = new z5l(1);
    public static final z5l d = new z5l(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ z5l(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.g1l
    public final boolean a(int i) {
        w6l w6lVar;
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
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    case 14:
                    case 15:
                        break;
                    default:
                        switch (i) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                                break;
                            default:
                                return false;
                        }
                        break;
                }
                return true;
            case 1:
                return q8k.a(i) != 0;
            default:
                if (i == 0) {
                    w6lVar = w6l.t;
                } else if (i == 1) {
                    w6lVar = w6l.u;
                } else if (i == 2) {
                    w6lVar = w6l.v;
                } else if (i == 3) {
                    w6lVar = w6l.w;
                } else if (i != 4) {
                    w6lVar = i != 5 ? null : w6l.y;
                } else {
                    w6lVar = w6l.x;
                }
                return w6lVar != null;
        }
    }
}
