package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum nbe implements c67 {
    t("SESSION_VERBOSITY_NONE"),
    u("GAUGES_AND_SYSTEM_EVENTS");

    public final boolean q;

    /* JADX WARN: Multi-variable type inference failed */
    nbe(String str) {
        this.q = i;
    }

    @Override // defpackage.c67
    public final int a() {
        return this.q ? 1 : 0;
    }
}
