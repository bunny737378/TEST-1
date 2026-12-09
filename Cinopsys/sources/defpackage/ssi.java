package defpackage;

import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ssi {
    public static final String a;

    static {
        oo6 oo6Var = new oo6("application/x-www-form-urlencoded");
        Charset charset = StandardCharsets.UTF_8;
        oo6Var.b("charset", charset == null ? null : charset.name());
        a = oo6Var.a();
    }

    public static void a(StringReader stringReader, cw5 cw5Var, boolean z) {
        jg2 jg2VarB = jg2.b(cw5.class, false);
        List listAsList = Arrays.asList(cw5.class);
        yv5 yv5Var = yv5.class.isAssignableFrom(cw5.class) ? cw5Var : null;
        Map map = Map.class.isAssignableFrom(cw5.class) ? cw5Var : null;
        w1 w1Var = new w1(cw5Var, (byte) 2);
        StringWriter stringWriter = new StringWriter();
        StringWriter stringWriter2 = new StringWriter();
        boolean z2 = true;
        while (true) {
            int i = stringReader.read();
            if (i == -1 || i == 38) {
                String string = stringWriter.toString();
                if (z) {
                    string = w42.a(string);
                }
                if (string.length() != 0) {
                    String strA = z ? w42.a(stringWriter2.toString()) : stringWriter2.toString();
                    pa5 pa5VarA = jg2VarB.a(string);
                    if (pa5VarA != null) {
                        Field field = pa5VarA.b;
                        Type typeJ = mn3.j(listAsList, field.getGenericType());
                        if (qsh.s(typeJ)) {
                            Class clsM = qsh.m(listAsList, qsh.k(typeJ));
                            w1Var.n0(field, clsM, mn3.i(mn3.j(listAsList, clsM), strA));
                        } else if (qsh.u(qsh.m(listAsList, typeJ), Iterable.class)) {
                            Collection collectionF = (Collection) pa5.a(field, cw5Var);
                            if (collectionF == null) {
                                collectionF = mn3.f(typeJ);
                                pa5VarA.e(cw5Var, collectionF);
                            }
                            collectionF.add(mn3.i(mn3.j(listAsList, typeJ == Object.class ? null : qsh.j(typeJ, Iterable.class, 0)), strA));
                        } else {
                            pa5VarA.e(cw5Var, mn3.i(mn3.j(listAsList, typeJ), strA));
                        }
                    } else if (map != null) {
                        ArrayList arrayList = (ArrayList) map.get(string);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            if (yv5Var != null) {
                                yv5Var.c(string, arrayList);
                            } else {
                                map.put(string, arrayList);
                            }
                        }
                        arrayList.add(strA);
                    }
                }
                StringWriter stringWriter3 = new StringWriter();
                StringWriter stringWriter4 = new StringWriter();
                if (i == -1) {
                    w1Var.s0();
                    return;
                } else {
                    stringWriter2 = stringWriter4;
                    z2 = true;
                    stringWriter = stringWriter3;
                }
            } else if (i != 61) {
                if (z2) {
                    stringWriter.write(i);
                } else {
                    stringWriter2.write(i);
                }
            } else if (z2) {
                z2 = false;
            } else {
                stringWriter2.write(i);
            }
        }
    }
}
