package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u {
    public void b(y1g y1gVar) {
        f().b(y1gVar);
    }

    public boolean c(aj1 aj1Var) {
        return this instanceof kj1;
    }

    public boolean d() {
        return this instanceof s3b;
    }

    public abstract aj1 f();

    public List g() {
        return Collections.EMPTY_LIST;
    }

    public boolean h() {
        return this instanceof kj1;
    }

    public bj1 j(de4 de4Var) {
        char cCharAt;
        int i = de4Var.f;
        CharSequence charSequence = de4Var.a.a;
        if (de4Var.h >= 4 || i >= charSequence.length() || charSequence.charAt(i) != '>') {
            return null;
        }
        int i2 = de4Var.d + de4Var.h;
        int i3 = i2 + 1;
        CharSequence charSequence2 = de4Var.a.a;
        int i4 = i + 1;
        if (i4 < charSequence2.length() && ((cCharAt = charSequence2.charAt(i4)) == '\t' || cCharAt == ' ')) {
            i3 = i2 + 2;
        }
        return new bj1(-1, i3, false);
    }

    public void e() {
    }

    public void a(v1g v1gVar) {
    }

    public void i(v17 v17Var) {
    }
}
