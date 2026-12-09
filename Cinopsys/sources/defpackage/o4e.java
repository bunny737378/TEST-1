package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class o4e extends la3 {
    public List A;
    public ArrayList B;
    public Iterator C;
    public List D;
    public long E;
    public /* synthetic */ Object F;
    public final /* synthetic */ d5e G;
    public int H;
    public wv0 v;
    public ArrayList w;
    public Set x;
    public ArrayList y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.G = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.F = obj;
        this.H |= Integer.MIN_VALUE;
        return this.G.b(null, null, this);
    }
}
