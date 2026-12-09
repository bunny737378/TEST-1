package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class tgi {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[pab.values().length];
        try {
            iArr[pab.FADE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[pab.FADE_AND_SCALE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[pab.SCALE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[pab.SLIDE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        a = iArr;
    }
}
