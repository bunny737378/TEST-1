package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gi {
    public final Object a;
    public final Object b;
    public final Object c;
    public Object d;

    public gi() {
        fjk fjkVar = new fjk((byte) 1);
        this.a = fjkVar;
        gi giVar = new gi((gi) null, fjkVar);
        this.c = giVar;
        this.b = giVar.h();
        z8a z8aVar = new z8a((byte) 19);
        this.d = z8aVar;
        giVar.j("require", new mfl(z8aVar));
        ((HashMap) z8aVar.t).put("internal.platform", sxk.b);
        giVar.j("runtime.counter", new cpk(Double.valueOf(0.0d)));
    }

    public static final gi a(n37 n37Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3) {
        n37Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        ne4Var3.getClass();
        return new gi(n37Var, ne4Var, ne4Var2, ne4Var3);
    }

    public final zfg b(ke keVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zfg zfgVar = (zfg) arrayList.get(i);
            if (zfgVar != null && zfgVar.b == keVar) {
                return zfgVar;
            }
        }
        zfg zfgVar2 = new zfg((Context) this.b, keVar);
        arrayList.add(zfgVar2);
        return zfgVar2;
    }

    public final boolean c(ke keVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.a).onActionItemClicked(b(keVar), new dk9((Context) this.b, (hgg) menuItem));
    }

    public final boolean d(ke keVar, uj9 uj9Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.a;
        zfg zfgVarB = b(keVar);
        rrf rrfVar = (rrf) this.d;
        Menu wk9Var = (Menu) rrfVar.get(uj9Var);
        if (wk9Var == null) {
            wk9Var = new wk9((Context) this.b, uj9Var);
            rrfVar.put(uj9Var, wk9Var);
        }
        return callback.onCreateActionMode(zfgVarB, wk9Var);
    }

    public final dsk e(gi giVar, s8l... s8lVarArr) {
        dsk dskVarU = dsk.i;
        for (s8l s8lVar : s8lVarArr) {
            dskVarU = sqh.U(s8lVar);
            u1l.k((gi) this.c);
            if ((dskVarU instanceof gsk) || (dskVarU instanceof csk)) {
                dskVarU = ((fjk) this.a).c(giVar, dskVarU);
            }
        }
        return dskVarU;
    }

    public final dsk f(dsk dskVar) {
        return ((fjk) this.b).c(this, dskVar);
    }

    public final dsk g(fnk fnkVar) {
        dsk dskVarC = dsk.i;
        Iterator itR = fnkVar.r();
        while (itR.hasNext()) {
            dskVarC = ((fjk) this.b).c(this, fnkVar.t(((Integer) itR.next()).intValue()));
            if (dskVarC instanceof kok) {
                break;
            }
        }
        return dskVarC;
    }

    public final gi h() {
        return new gi(this, (fjk) this.b);
    }

    public final boolean i(String str) {
        if (((HashMap) this.c).containsKey(str)) {
            return true;
        }
        gi giVar = (gi) this.a;
        if (giVar != null) {
            return giVar.i(str);
        }
        return false;
    }

    public final void j(String str, dsk dskVar) {
        gi giVar;
        HashMap map = (HashMap) this.c;
        if (!map.containsKey(str) && (giVar = (gi) this.a) != null && giVar.i(str)) {
            giVar.j(str, dskVar);
        } else {
            if (((HashMap) this.d).containsKey(str)) {
                return;
            }
            if (dskVar == null) {
                map.remove(str);
            } else {
                map.put(str, dskVar);
            }
        }
    }

    public final void k(String str, dsk dskVar) {
        if (((HashMap) this.d).containsKey(str)) {
            return;
        }
        HashMap map = (HashMap) this.c;
        if (dskVar == null) {
            map.remove(str);
        } else {
            map.put(str, dskVar);
        }
    }

    public final dsk l(String str) {
        HashMap map = (HashMap) this.c;
        if (map.containsKey(str)) {
            return (dsk) map.get(str);
        }
        gi giVar = (gi) this.a;
        if (giVar != null) {
            return giVar.l(str);
        }
        ds.i(bjb.D(str, " is not defined"));
        return null;
    }

    public gi(n37 n37Var, ne4 ne4Var, ne4 ne4Var2, ne4 ne4Var3) {
        this.a = n37Var;
        this.b = ne4Var;
        this.c = ne4Var2;
        this.d = ne4Var3;
    }

    public gi(gi giVar, fjk fjkVar) {
        this.c = new HashMap();
        this.d = new HashMap();
        this.a = giVar;
        this.b = fjkVar;
    }

    public gi(Activity activity, oag oagVar) {
        oagVar.getClass();
        blc blcVarB = oagVar.b();
        hqb hqbVarC = oagVar.c();
        this.a = activity;
        this.b = blcVarB;
        this.c = hqbVarC;
        this.d = rag.t;
    }

    public gi(Context context, ActionMode.Callback callback) {
        this.b = context;
        this.a = callback;
        this.c = new ArrayList();
        this.d = new rrf(0);
    }

    public gi(long j, long j2, long j3) {
        this.a = tl8.B(new ysf(j));
        this.b = tl8.B(new rma(j2));
        this.c = tl8.B(new rma(j3));
        this.d = tl8.B(new rma(j2));
    }

    public gi(fo6 fo6Var, StringBuilder sb) {
        Class<?> cls = fo6Var.getClass();
        this.d = Arrays.asList(cls);
        this.c = jg2.b(cls, true);
        this.b = sb;
        this.a = new w1(fo6Var, (byte) 2);
    }
}
