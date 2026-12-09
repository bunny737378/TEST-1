package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class v1g {
    public final CharSequence a;
    public final y1g b;

    public v1g(CharSequence charSequence, y1g y1gVar) {
        Objects.requireNonNull(charSequence, "content must not be null");
        this.a = charSequence;
        this.b = y1gVar;
    }

    public final v1g a(int i, int i2) {
        int i3;
        CharSequence charSequenceSubSequence = this.a.subSequence(i, i2);
        y1g y1gVar = this.b;
        return new v1g(charSequenceSubSequence, (y1gVar == null || (i3 = i2 - i) == 0) ? null : new y1g(y1gVar.a, y1gVar.b + i, y1gVar.c + i, i3));
    }
}
