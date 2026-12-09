package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class xgl {
    public static final wgl f;
    public static final wgl h;
    public static final rkk a = new rkk("cause", Throwable.class, false, false);
    public static final rkk b = new rkk("ratelimit_count", Integer.class, false, false);
    public static final rkk c = new rkk("sampling_count", Integer.class, false, false);
    public static final rkk d = new rkk("ratelimit_period", qgl.class, false, false);
    public static final rkk e = new rkk("skipped", Integer.class, false, false);
    public static final rkk g = new rkk("forced", Boolean.class, false, false);
    public static final rkk i = new rkk("stack_size", zkk.class, false, false);

    static {
        boolean z = true;
        f = new wgl("group_by", Object.class, z, z, (byte) 0);
        h = new wgl("tags", qmk.class, false, z, (byte) 1);
    }
}
