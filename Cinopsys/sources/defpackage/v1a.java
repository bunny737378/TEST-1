package defpackage;

import java.io.FileOutputStream;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes.dex */
public final class v1a extends la3 {
    public final /* synthetic */ x1a A;
    public int B;
    public ojg v;
    public v4a w;
    public FileOutputStream x;
    public FileLock y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1a(x1a x1aVar, ja3 ja3Var) {
        super(ja3Var);
        this.A = x1aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(this, null);
    }
}
