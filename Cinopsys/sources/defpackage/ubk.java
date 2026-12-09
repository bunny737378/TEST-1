package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ubk {
    public static final String i = df8.g("WorkContinuationImpl");
    public final gck a;
    public final String b;
    public final y05 c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f = new ArrayList();
    public boolean g;
    public ehd h;

    public ubk(gck gckVar, String str, y05 y05Var, List list, int i2) {
        this.a = gckVar;
        this.b = str;
        this.c = y05Var;
        this.d = list;
        this.e = new ArrayList(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (y05Var == y05.q && ((yck) list.get(i3)).b.u != Long.MAX_VALUE) {
                ds.i("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
                throw null;
            }
            String string = ((yck) list.get(i3)).a.toString();
            string.getClass();
            this.e.add(string);
            this.f.add(string);
        }
    }

    public static HashSet b(ubk ubkVar) {
        HashSet hashSet = new HashSet();
        ubkVar.getClass();
        return hashSet;
    }

    public final ehd a() {
        if (this.g) {
            df8.e().h(i, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        } else {
            gck gckVar = this.a;
            this.h = bf3.O(gckVar.b.g, "EnqueueRunnable_" + this.c.name(), gckVar.d.a, new p5h(this, (byte) 4));
        }
        return this.h;
    }
}
