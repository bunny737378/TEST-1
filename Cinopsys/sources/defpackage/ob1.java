package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ob1 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[s71.values().length];
        try {
            iArr[s71.Overlay.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[s71.EdgeToEdge.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[s71.Nested.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
    }
}
