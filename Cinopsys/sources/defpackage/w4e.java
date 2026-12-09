package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class w4e extends la3 {
    public HashMap A;
    public wh9 B;
    public /* synthetic */ Object C;
    public final /* synthetic */ d5e D;
    public int E;
    public wv0 v;
    public HashMap w;
    public ArrayList x;
    public Iterator y;
    public n45 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.D = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.i(null, this);
    }
}
