package com.google.mediapipe.examples.objectdetection;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@org.junit.runner.RunWith(value = androidx.test.ext.junit.runners.AndroidJUnit4.class)
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u0002R\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/google/mediapipe/examples/objectdetection/ObjectDetectorTest;", "", "()V", "expectedCategoriesForImageAndLiveStreamMode", "", "Lcom/google/mediapipe/tasks/components/containers/Category;", "kotlin.jvm.PlatformType", "expectedCategoryForVideoMode", "detectionResultsFromImageModeFallsWithinAcceptedRange", "", "detectionResultsFromLiveStreamModeFallsWithinAcceptedRange", "detectionResultsFromVideoModeFallsWithinAcceptedRange", "getVideoUri", "Landroid/net/Uri;", "videoName", "", "loadImage", "Landroid/graphics/Bitmap;", "fileName", "Companion", "app_debugAndroidTest"})
public final class ObjectDetectorTest {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TEST_IMAGE_NAME = "test_image.jpg";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TEST_VIDEO_NAME = "test_video.mp4";
    private static java.util.concurrent.locks.ReentrantLock lock;
    private static java.util.concurrent.locks.Condition condition;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.google.mediapipe.tasks.components.containers.Category> expectedCategoriesForImageAndLiveStreamMode = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.google.mediapipe.tasks.components.containers.Category> expectedCategoryForVideoMode = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.google.mediapipe.examples.objectdetection.ObjectDetectorTest.Companion Companion = null;
    
    public ObjectDetectorTest() {
        super();
    }
    
    @org.junit.BeforeClass()
    @kotlin.jvm.JvmStatic()
    public static final void setup() {
    }
    
    /**
     * Verify that the result returned from the Object Detector Helper with
     * LIVE_STREAM mode is within the acceptable range to the expected result.
     */
    @org.junit.Test()
    public final void detectionResultsFromLiveStreamModeFallsWithinAcceptedRange() {
    }
    
    /**
     * Verify that the result returned from Object Detector Helper with
     * VIDEO mode is within the acceptable range to the expected result.
     * The result is the average of all frames.
     */
    @org.junit.Test()
    public final void detectionResultsFromVideoModeFallsWithinAcceptedRange() {
    }
    
    /**
     * Verify that the result returned from the Object Detector Helper with
     * IMAGE mode is within the acceptable range to the expected result.
     */
    @org.junit.Test()
    public final void detectionResultsFromImageModeFallsWithinAcceptedRange() {
    }
    
    @kotlin.jvm.Throws(exceptionClasses = {java.lang.Exception.class})
    private final android.graphics.Bitmap loadImage(java.lang.String fileName) throws java.lang.Exception {
        return null;
    }
    
    @kotlin.jvm.Throws(exceptionClasses = {java.lang.Exception.class})
    private final android.net.Uri getVideoUri(java.lang.String videoName) throws java.lang.Exception {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/google/mediapipe/examples/objectdetection/ObjectDetectorTest$Companion;", "", "()V", "TEST_IMAGE_NAME", "", "TEST_VIDEO_NAME", "condition", "Ljava/util/concurrent/locks/Condition;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "setup", "", "app_debugAndroidTest"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.junit.BeforeClass()
        @kotlin.jvm.JvmStatic()
        public final void setup() {
        }
    }
}