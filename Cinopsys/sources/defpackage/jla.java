package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class jla {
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
        a = iArr;
    }
}
