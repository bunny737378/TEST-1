package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class szb implements z2c {
    public final lv1 a;

    public szb(lv1 lv1Var) {
        this.a = lv1Var;
    }

    public final lv1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof szb) && this.a == ((szb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowCalendarFilter(filter=" + this.a + ")";
    }
}
