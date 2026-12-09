package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uq4 {
    public static final uq4 b;
    public final tq4 a;

    static {
        new uq4(new ae0((byte) 27));
        new uq4(new er4((byte) 1));
        new uq4(new er4((byte) 3));
        b = new uq4(new er4((byte) 2));
        new uq4(new ae0((byte) 28));
        new uq4(new er4((byte) 0));
        new uq4(new ae0((byte) 29));
    }

    public uq4(fr4 fr4Var) {
        if (tbh.a.get()) {
            this.a = new sq4(fr4Var, (byte) 1);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.a = new sq4(fr4Var, (byte) 0);
        } else {
            this.a = new ztk(fr4Var, (byte) 20);
        }
    }
}
