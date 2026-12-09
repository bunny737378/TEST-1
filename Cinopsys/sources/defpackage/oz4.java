package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum oz4 implements mka {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("EVENT_TYPE_UNKNOWN"),
    t("SESSION_START");

    public final boolean q;

    /* JADX WARN: Multi-variable type inference failed */
    oz4(String str) {
        this.q = i;
    }

    @Override // defpackage.mka
    public final int a() {
        return this.q ? 1 : 0;
    }
}
