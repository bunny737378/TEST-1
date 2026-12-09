package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class f17 extends zlb {
    public final boolean l;

    public f17(String str, sv5 sv5Var) {
        super(str, sv5Var, 1);
        this.l = true;
    }

    @Override // defpackage.zlb
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f17) {
            i9e i9eVar = (i9e) obj;
            if (this.a.equals(i9eVar.a())) {
                f17 f17Var = (f17) obj;
                if (f17Var.l && Arrays.equals((i9e[]) this.j.getValue(), (i9e[]) f17Var.j.getValue())) {
                    int iF = i9eVar.f();
                    int i = this.c;
                    if (i == iF) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (e77.i(j(i2).a(), i9eVar.j(i2).a()) && e77.i(j(i2).e(), i9eVar.j(i2).e())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.i9e
    public final boolean h() {
        return this.l;
    }

    @Override // defpackage.zlb
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
