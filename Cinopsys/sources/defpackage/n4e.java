package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n4e extends la3 {
    public Iterator A;
    public /* synthetic */ Object B;
    public final /* synthetic */ d5e C;
    public int D;
    public wv0 v;
    public List w;
    public Set x;
    public List y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.C = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.a(null, null, this);
    }
}
