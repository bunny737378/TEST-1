package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ml8 extends j2 {
    public final /* synthetic */ ol8 q;

    public ml8(ol8 ol8Var) {
        this.q = ol8Var;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.a.groupCount() + 1;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return super.contains((String) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        String strGroup = this.q.a.group(i);
        return strGroup == null ? "" : strGroup;
    }

    @Override // defpackage.j2, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof String) {
            return super.indexOf((String) obj);
        }
        return -1;
    }

    @Override // defpackage.j2, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof String) {
            return super.lastIndexOf((String) obj);
        }
        return -1;
    }
}
