package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class jp0 {
    public lp0 a;
    public List b;
    public List c;
    public Boolean d;
    public kf3 e;
    public List f;
    public int g;
    public byte h;

    public final kp0 a() {
        lp0 lp0Var;
        if (this.h == 1 && (lp0Var = this.a) != null) {
            return new kp0(lp0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }
}
