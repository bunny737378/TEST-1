package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class kla {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[kag.values().length];
        try {
            iArr[kag.TEST_STORE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[kag.PLAY_STORE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[kag.AMAZON.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[kag.GALAXY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
