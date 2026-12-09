package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tm1 {
    public final float a;

    public tm1(int i, float f) {
        this.a = (i & 1) != 0 ? 1.15f : f;
    }

    public final float a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tm1) && Float.compare(this.a, ((tm1) obj).a) == 0;
    }

    public final int hashCode() {
        return (((((Float.hashCode(this.a) * 31) + 1056964608) * 31) + 1153138688) * 31) + 180;
    }

    public final String toString() {
        return "BounceAnimationConfig(targetScale=" + this.a + ", dampingRatio=0.5, stiffness=1500.0, durationMs=180)";
    }
}
