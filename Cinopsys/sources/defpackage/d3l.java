package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d3l implements mok {
    public static final d3l b = new d3l(0);
    public static final d3l c = new d3l(1);
    public static final d3l d = new d3l(2);
    public static final d3l e = new d3l(3);
    public static final d3l f = new d3l(4);
    public static final d3l g = new d3l(5);
    public static final d3l h = new d3l(6);
    public static final d3l i = new d3l(7);
    public static final d3l j = new d3l(8);
    public static final d3l k = new d3l(9);
    public static final d3l l = new d3l(10);
    public static final d3l m = new d3l(11);
    public static final d3l n = new d3l(12);
    public static final d3l o = new d3l(13);
    public final /* synthetic */ byte a;

    public /* synthetic */ d3l(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.mok
    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 1:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 2:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 3:
                return qsh.Q(i2) != 0;
            case 4:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 5:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case 6:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 7:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 8:
                return i2 == 0 || i2 == 1;
            case 9:
                return i2 == 1 || i2 == 2;
            case 10:
                return q8k.b(i2) != 0;
            case 11:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case 12:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            default:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
        }
    }
}
