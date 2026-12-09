package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class kd8 {
    public final Locale a;

    public kd8(Locale locale) {
        this.a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof kd8)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return e77.i(this.a.toLanguageTag(), ((kd8) obj).a.toLanguageTag());
    }

    public final int hashCode() {
        return this.a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.a.toLanguageTag();
    }
}
