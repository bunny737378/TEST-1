package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vyg implements dfg {
    public final List a;
    public final String b;
    public final List c;
    public final hqb d;
    public final zrf e;

    public vyg(List list, hqb hqbVar, zrf zrfVar) {
        hqbVar.getClass();
        zrfVar.getClass();
        this.a = list;
        this.b = "testBasePlanId";
        this.c = mp4.q;
        this.d = hqbVar;
        this.e = zrfVar;
    }

    @Override // defpackage.dfg
    public final List a() {
        return this.c;
    }

    @Override // defpackage.dfg
    public final blc b() {
        return this.e;
    }

    @Override // defpackage.dfg
    public final hqb c() {
        return this.d;
    }

    @Override // defpackage.dfg
    public final List d() {
        return this.a;
    }

    @Override // defpackage.dfg
    public final String e() {
        return this.d.q;
    }

    @Override // defpackage.dfg
    public final String getId() {
        int size = this.a.size();
        String str = this.b;
        return size == 1 ? str : str.concat(":testOfferId");
    }
}
