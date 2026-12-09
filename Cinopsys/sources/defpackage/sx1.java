package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sx1 implements vj5 {
    public static final sx1 a = new sx1();
    public static Boolean b;

    public static boolean i() {
        return b != null;
    }

    public static void j() {
        b = null;
    }

    @Override // defpackage.vj5
    public final boolean c() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw lra.g("canFocus is read before it is written");
    }

    @Override // defpackage.vj5
    public final void e(boolean z) {
        b = Boolean.valueOf(z);
    }
}
