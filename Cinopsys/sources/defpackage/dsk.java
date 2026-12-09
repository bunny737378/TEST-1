package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public interface dsk {
    public static final osk i = new osk();
    public static final bsk j = new bsk();
    public static final kok k = new kok("continue");
    public static final kok l = new kok("break");
    public static final kok m = new kok("return");
    public static final unk n = new unk(Boolean.TRUE);
    public static final unk o = new unk(Boolean.FALSE);
    public static final lsk p = new lsk("");

    Boolean b();

    Iterator d();

    Double e();

    String f();

    dsk o(String str, gi giVar, ArrayList arrayList);

    dsk p();
}
