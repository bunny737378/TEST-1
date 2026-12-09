package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class pgd {
    public final Context b;
    public final String c;
    public Executor f;
    public Executor g;
    public bh h;
    public boolean i;
    public boolean o;
    public boolean p;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final u9a j = new u9a();
    public final LinkedHashSet k = new LinkedHashSet();
    public final LinkedHashSet l = new LinkedHashSet();
    public final ArrayList m = new ArrayList();
    public boolean n = true;
    public final kg2 a = r1d.a(WorkDatabase.class);

    public pgd(Context context, String str) {
        this.b = context;
        this.c = str;
    }

    public final void a(bm9... bm9VarArr) {
        for (bm9 bm9Var : bm9VarArr) {
            Integer numValueOf = Integer.valueOf(bm9Var.a);
            LinkedHashSet linkedHashSet = this.l;
            linkedHashSet.add(numValueOf);
            linkedHashSet.add(Integer.valueOf(bm9Var.b));
        }
        for (bm9 bm9Var2 : (bm9[]) Arrays.copyOf(bm9VarArr, bm9VarArr.length)) {
            this.j.a(bm9Var2);
        }
    }
}
