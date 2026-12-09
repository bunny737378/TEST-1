package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class aqb {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ bqb f;

    public aqb(bqb bqbVar, List list) {
        this.f = bqbVar;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            m17.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
