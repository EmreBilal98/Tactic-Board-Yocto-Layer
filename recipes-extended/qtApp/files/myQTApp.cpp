#include <QApplication>
#include <QFontDatabase>
#include <QLabel>
#include <QWidget>

int main(int argc, char *argv[]){

	QApplication app(argc, argv);
	QLabel hello("<center>HELLO WORLD!</center>");
	hello.setWindowTitle("My first QT");

	QStringList fonts = QFontDatabase::families();
    qDebug() << "Available fonts:" << fonts; 

	hello.resize(100, 100);
	hello.show();

	return app.exec();
}
