package defpackage;

import j$.time.DateTimeException;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dvi {
    public static final cvg a = new cvg(new avi(1));
    public static final cvg b = new cvg(new avi(2));
    public static final cvg c = new cvg(new avi(3));

    public static final wui a(String str, DateTimeFormatter dateTimeFormatter) {
        try {
            return new wui((ZoneOffset) dateTimeFormatter.parse(str, new cvi()));
        } catch (DateTimeException e) {
            throw new pt3((Throwable) e);
        }
    }
}
