package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ur1 {
    public final float a;

    public ur1(float f) {
        this.a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ur1)) {
            return false;
        }
        return cf4.c(this.a, ((ur1) obj).a) && cf4.c(0.0f, 0.0f) && cf4.c(0.0f, 0.0f) && cf4.c(1.0f, 1.0f) && cf4.c(0.0f, 0.0f);
    }

    public final int hashCode() {
        return ((Float.hashCode(this.a) * 29791) + 1065353216) * 31;
    }
}
