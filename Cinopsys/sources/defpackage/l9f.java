package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l9f implements lb7 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String[] c;

    public /* synthetic */ l9f(String[] strArr, byte b) {
        this.b = b;
        this.c = strArr;
    }

    @Override // java.lang.annotation.Annotation
    public final /* synthetic */ Class annotationType() {
        switch (this.b) {
        }
        return lb7.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        byte b = this.b;
        String[] strArr = this.c;
        switch (b) {
            case 0:
                return (obj instanceof lb7) && Arrays.equals(strArr, ((lb7) obj).names());
            default:
                return (obj instanceof lb7) && Arrays.equals(strArr, ((lb7) obj).names());
        }
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        int iHashCode;
        byte b = this.b;
        String[] strArr = this.c;
        switch (b) {
            case 0:
                iHashCode = Arrays.hashCode(strArr);
                break;
            default:
                iHashCode = Arrays.hashCode(strArr);
                break;
        }
        return 397397176 ^ iHashCode;
    }

    @Override // defpackage.lb7
    public final /* synthetic */ String[] names() {
        byte b = this.b;
        return this.c;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        byte b = this.b;
        String string = Arrays.toString(this.c);
        switch (b) {
            case 0:
                break;
        }
        return lra.p("@kotlinx.serialization.json.JsonNames(names=", string, ")");
    }
}
