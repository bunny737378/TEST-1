package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class npe implements xn3 {
    public final vi a;
    public final qw0 b;
    public final Context c;
    public final String d;
    public final cvg e;
    public final Set f;

    public npe(Context context, String str, Set set, vi viVar, qw0 qw0Var) {
        set.getClass();
        f6a f6aVar = new f6a((Object) context, (Object) str, (byte) 12);
        this.a = viVar;
        this.b = qw0Var;
        this.c = context;
        this.d = str;
        this.e = new cvg(f6aVar);
        this.f = set == ppe.a ? null : ql2.C1(set);
    }

    @Override // defpackage.xn3
    public final void a() throws IOException {
        cvg cvgVar = this.e;
        SharedPreferences.Editor editorEdit = ((SharedPreferences) cvgVar.getValue()).edit();
        Set set = this.f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            w46.k("Unable to delete migrated keys from SharedPreferences.");
            return;
        }
        if (((SharedPreferences) cvgVar.getValue()).getAll().isEmpty()) {
            c6e.a0(this.c, this.d);
        }
        if (set != null) {
            set.clear();
        }
    }

    @Override // defpackage.xn3
    public final Object b(Object obj, zn3 zn3Var) {
        return this.b.g(new qpe((SharedPreferences) this.e.getValue(), this.f), obj, zn3Var);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xn3
    public final Object c(ja3 ja3Var, Object obj) throws Exception {
        mpe mpeVar;
        if (ja3Var instanceof mpe) {
            mpeVar = (mpe) ja3Var;
            int i = mpeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mpeVar.x = i - Integer.MIN_VALUE;
            } else {
                mpeVar = new mpe(this, (la3) ja3Var);
            }
        } else {
            mpeVar = new mpe(this, (la3) ja3Var);
        }
        Object objP = mpeVar.v;
        int i2 = mpeVar.x;
        boolean z = true;
        if (i2 == 0) {
            d26.N(objP);
            mpeVar.x = 1;
            objP = this.a.p(obj, mpeVar);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objP);
        }
        if (!((Boolean) objP).booleanValue()) {
            return Boolean.FALSE;
        }
        cvg cvgVar = this.e;
        Set set = this.f;
        if (set == null) {
            Map<String, ?> all = ((SharedPreferences) cvgVar.getValue()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            Set set2 = set;
            SharedPreferences sharedPreferences = (SharedPreferences) cvgVar.getValue();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPreferences.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
