package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum bd0 implements c67 {
    t("APPLICATION_PROCESS_STATE_UNKNOWN"),
    u("FOREGROUND"),
    v("BACKGROUND"),
    w("FOREGROUND_BACKGROUND");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    bd0(String str) {
        this.q = i;
    }

    @Override // defpackage.c67
    public final int a() {
        return this.q;
    }
}
