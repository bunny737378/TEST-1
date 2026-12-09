package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class znk implements ucg, a6l {
    public Object q;

    public znk(byte b) {
        switch (b) {
            case 3:
                this.q = new Object();
                break;
            case 4:
                this.q = new v02();
                break;
            case 5:
                this.q = tl8.B(Boolean.FALSE);
                break;
            default:
                a3a a3aVar = q47.a;
                this.q = new a3a();
                break;
        }
    }

    public void A(String str) {
        str.getClass();
    }

    public void B(String str) {
        str.getClass();
    }

    public abstract void C(byte[] bArr, int i, int i2);

    public abstract void D(int i, int i2);

    public boolean E(Level level) {
        return true;
    }

    public abstract void F(int i, int i2);

    public abstract void G(tgl tglVar);

    public abstract void H(int i, int i2);

    public void I(RuntimeException runtimeException, tgl tglVar) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public abstract void J(int i, int i2);

    public abstract void K(int i, long j);

    public abstract void L(int i, long j);

    public abstract void M(int i, boolean z);

    public abstract void N(int i, String str);

    public abstract void O(int i, onk onkVar);

    public void P() {
        n0l n0lVar = ((f4l) this.q).y;
        f4l.m(n0lVar);
        n0lVar.P();
    }

    public abstract void Q(onk onkVar);

    public abstract void R(int i, byte[] bArr);

    public abstract void S(ink inkVar);

    public abstract void T(byte b);

    public abstract void U(int i);

    public abstract void V(int i);

    public abstract void W(int i);

    public abstract void X(long j);

    public abstract void Y(long j);

    public abstract void Z(String str);

    @Override // defpackage.ucg
    public final Set a() {
        Set setEntrySet = ((Map) this.q).entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    @Override // defpackage.a6l
    public final dvg c() {
        return ((f4l) this.q).u;
    }

    @Override // defpackage.a6l
    public final k2l d() {
        k2l k2lVar = ((f4l) this.q).x;
        f4l.m(k2lVar);
        return k2lVar;
    }

    @Override // defpackage.a6l
    public final xe8 e() {
        return ((f4l) this.q).C;
    }

    @Override // defpackage.ucg
    public final void f(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        List listM = m(str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            B((String) it.next());
        }
        vl2.x0(listM, iterable);
    }

    @Override // defpackage.a6l
    public final n0l g() {
        n0l n0lVar = ((f4l) this.q).y;
        f4l.m(n0lVar);
        return n0lVar;
    }

    @Override // defpackage.a6l
    public final Context h() {
        return ((f4l) this.q).q;
    }

    public final void i(String str, String str2) {
        str.getClass();
        str2.getClass();
        B(str2);
        m(str).add(str2);
    }

    public abstract void j(s32 s32Var);

    public abstract void k();

    public abstract void l();

    public final List m(String str) {
        Map map = (Map) this.q;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        A(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public final String n(String str) {
        List listO = o(str);
        if (listO != null) {
            return (String) ql2.M0(listO);
        }
        return null;
    }

    public final List o(String str) {
        str.getClass();
        return (List) ((Map) this.q).get(str);
    }

    public abstract pm7 p(int i, int i2, int i3, long j);

    public abstract Object q();

    public final List r(om7 om7Var, int i, long j) {
        a3a a3aVar = (a3a) this.q;
        List list = (List) a3aVar.b(i);
        if (list != null) {
            return list;
        }
        List listA = om7Var.a(i);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((sa9) listA.get(i2)).I(j));
        }
        a3aVar.j(i, arrayList);
        return arrayList;
    }

    public abstract Object s();

    public final void t(Object obj, jgc jgcVar) {
        jgcVar.getClass();
        ((LinkedHashMap) this.q).put(obj, jgcVar);
    }

    public abstract gt5 u(s32 s32Var);

    public abstract void v(s32 s32Var);

    public final void w(String str, String str2) {
        str2.getClass();
        B(str2);
        List listM = m(str);
        listM.clear();
        listM.add(str2);
    }

    public abstract void x(Object obj);

    public void z() {
    }

    public void y(qgi qgiVar) {
    }

    public znk(f4l f4lVar) {
        ual.p(f4lVar);
        this.q = f4lVar;
    }

    public znk(int i) {
        this.q = new LinkedHashMap(i >= 0 ? i < 3 ? i + 1 : i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Integer.MAX_VALUE : i);
    }

    public znk(String str) {
        this.q = str;
    }
}
