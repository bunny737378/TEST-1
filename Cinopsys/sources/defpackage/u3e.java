package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u3e extends la3 {
    public int A;
    public List v;
    public List w;
    public Map x;
    public /* synthetic */ Object y;
    public final /* synthetic */ f3e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3e(f3e f3eVar, ja3 ja3Var) {
        super(ja3Var);
        this.z = f3eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(null, this);
    }
}
