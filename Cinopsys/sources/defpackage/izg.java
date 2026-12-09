package defpackage;

import android.view.textclassifier.TextClassification;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class izg {
    public final CharSequence a;
    public final long b;
    public final TextClassification c;
    public final ArrayList d;

    public izg(CharSequence charSequence, long j, TextClassification textClassification, ArrayList arrayList) {
        this.a = charSequence;
        this.b = j;
        this.c = textClassification;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof izg)) {
            return false;
        }
        izg izgVar = (izg) obj;
        return e77.i(this.a, izgVar.a) && h5h.c(this.b, izgVar.b) && e77.i(this.c, izgVar.c) && this.d.equals(izgVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = h5h.c;
        return this.d.hashCode() + ((this.c.hashCode() + bjb.d(iHashCode, 31, this.b)) * 31);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.a) + ", selection=" + h5h.i(this.b) + ", textClassification=" + this.c + ", icons=" + this.d + ")";
    }
}
