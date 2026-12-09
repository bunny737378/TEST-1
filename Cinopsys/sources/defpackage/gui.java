package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gui {
    public final tgd a;
    public final lud b = new lud((byte) 12);
    public final lud c = new lud((byte) 13);

    public gui(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final c83 a() {
        tse tseVar = new tse(2, null, (byte) 20);
        return jn4.D(this.a, new String[]{"user_profile"}, tseVar);
    }

    public final c83 b() {
        tse tseVar = new tse(2, null, (byte) 21);
        return jn4.D(this.a, new String[]{"user_settings"}, tseVar);
    }
}
