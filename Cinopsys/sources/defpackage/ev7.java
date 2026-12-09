package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ev7 implements zn5 {
    public final float a;

    public ev7(float f) {
        this.a = f;
    }

    @Override // defpackage.zn5
    public final float a(float f) {
        return f / this.a;
    }

    @Override // defpackage.zn5
    public final float b(float f) {
        return f * this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ev7) && Float.compare(this.a, ((ev7) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.a + ")";
    }
}
