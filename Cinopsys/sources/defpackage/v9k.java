package defpackage;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v9k {
    public final hak a;
    public u27[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public v9k(hak hakVar) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = hakVar;
        c(hakVar);
    }

    public final void a() {
        u27[] u27VarArr = this.b;
        if (u27VarArr != null) {
            u27 u27VarI = u27VarArr[0];
            u27 u27VarI2 = u27VarArr[1];
            hak hakVar = this.a;
            if (u27VarI2 == null) {
                u27VarI2 = hakVar.a.i(2);
            }
            if (u27VarI == null) {
                u27VarI = hakVar.a.i(1);
            }
            h(u27.a(u27VarI, u27VarI2));
            u27 u27Var = this.b[bki.I(16)];
            if (u27Var != null) {
                g(u27Var);
            }
            u27 u27Var2 = this.b[bki.I(32)];
            if (u27Var2 != null) {
                e(u27Var2);
            }
            u27 u27Var3 = this.b[bki.I(64)];
            if (u27Var3 != null) {
                i(u27Var3);
            }
        }
    }

    public abstract hak b();

    public void c(hak hakVar) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> listF = hakVar.a.f(i);
            int I = bki.I(i);
            this.c[I] = (Rect[]) listF.toArray(new Rect[listF.size()]);
            if (i != 8) {
                List<Rect> listG = hakVar.a.g(i);
                this.d[I] = (Rect[]) listG.toArray(new Rect[listG.size()]);
            }
        }
    }

    public void d(int i, u27 u27Var) {
        if (this.b == null) {
            this.b = new u27[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[bki.I(i2)] = u27Var;
            }
        }
    }

    public abstract void f(u27 u27Var);

    public abstract void h(u27 u27Var);

    public v9k() {
        this(new hak((hak) null));
    }

    public void e(u27 u27Var) {
    }

    public void g(u27 u27Var) {
    }

    public void i(u27 u27Var) {
    }
}
