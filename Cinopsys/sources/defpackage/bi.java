package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bi implements et5 {
    public final /* synthetic */ byte q;
    public static final bi t = new bi(0);
    public static final bi u = new bi(1);
    public static final bi v = new bi(2);
    public static final bi w = new bi(3);
    public static final bi x = new bi(4);
    public static final bi y = new bi(5);
    public static final bi z = new bi(6);
    public static final bi A = new bi(7);

    public /* synthetic */ bi(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
                return woiVar;
            case 2:
                return new wl2(5620469498617266176L);
            case 3:
            case 4:
            case 5:
                return woiVar;
            case 6:
                return "There is more input to consume";
            default:
                return new wl2(-72057594037927936L);
        }
    }
}
