package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s1d {
    public static String a(eu5 eu5Var) {
        String string = eu5Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
