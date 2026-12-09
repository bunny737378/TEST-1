package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j5a implements oa5 {
    public final gqi a;
    public final List b;
    public final String c;

    public j5a(gqi gqiVar, List list, String str) {
        gqiVar.getClass();
        this.a = gqiVar;
        this.b = list;
        this.c = str;
        int size = list.size();
        int i = (gqiVar.c - (gqiVar.b ? 1 : 0)) + 1;
        if (size == i) {
            return;
        }
        StringBuilder sb = new StringBuilder("The number of values (");
        sb.append(list.size());
        sb.append(") in ");
        sb.append(list);
        sb.append(" does not match the range of the field (");
        ds.g(cg5.o(sb, i, ')'));
        throw null;
    }

    @Override // defpackage.oa5
    public final c23 a() {
        return new c23();
    }

    @Override // defpackage.oa5
    public final v4b b() {
        vjk vjkVar = new vjk(this);
        StringBuilder sb = new StringBuilder("one of ");
        List list = this.b;
        sb.append(list);
        sb.append(" for ");
        sb.append(this.c);
        return new v4b(bn1.N(new qcg(list, vjkVar, sb.toString())), mp4.q);
    }

    @Override // defpackage.oa5
    public final /* bridge */ /* synthetic */ u0 c() {
        return this.a;
    }
}
