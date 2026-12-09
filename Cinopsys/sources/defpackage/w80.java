package defpackage;

import android.graphics.Typeface;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class w80 {
    public final Typeface a;
    public final String b;
    public final int c;

    public w80(Typeface typeface, String str, int i) {
        this.a = typeface;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w80)) {
            return false;
        }
        w80 w80Var = (w80) obj;
        return this.c == w80Var.c && Objects.equals(this.a, w80Var.a) && Objects.equals(this.b, w80Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
    }
}
