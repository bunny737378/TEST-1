package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class eak {
    public static final hak b;
    public final hak a;

    static {
        v9k p9kVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            p9kVar = new u9k();
        } else if (i >= 35) {
            p9kVar = new t9k();
        } else if (i >= 34) {
            p9kVar = new s9k();
        } else if (i >= 31) {
            p9kVar = new r9k();
        } else if (i >= 30) {
            p9kVar = new q9k();
        } else {
            p9kVar = i >= 29 ? new p9k() : new o9k();
        }
        b = p9kVar.b().a.a().a.b().a.c();
    }

    public eak(hak hakVar) {
        this.a = hakVar;
    }

    public hak a() {
        return this.a;
    }

    public hak b() {
        return this.a;
    }

    public hak c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eak)) {
            return false;
        }
        eak eakVar = (eak) obj;
        return t() == eakVar.t() && s() == eakVar.s() && Objects.equals(n(), eakVar.n()) && Objects.equals(l(), eakVar.l()) && Objects.equals(h(), eakVar.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public bd4 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public u27 i(int i) {
        return u27.e;
    }

    public u27 j(int i) {
        if ((i & 8) == 0) {
            return u27.e;
        }
        ds.i("Unable to query the maximum insets for IME");
        return null;
    }

    public u27 k() {
        return n();
    }

    public u27 l() {
        return u27.e;
    }

    public u27 m() {
        return n();
    }

    public u27 n() {
        return u27.e;
    }

    public u27 o() {
        return n();
    }

    public hak r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(int i) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void C(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(hak hakVar) {
    }

    public void p(View view) {
    }

    public void v(ed4 ed4Var) {
    }

    public void w(u27[] u27VarArr) {
    }

    public void x(u27 u27Var) {
    }

    public void y(hak hakVar) {
    }

    public void z(u27 u27Var) {
    }
}
