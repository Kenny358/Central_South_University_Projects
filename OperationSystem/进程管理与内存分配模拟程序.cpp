#include<iostream>
#include<conio.h>//界面头文件
using namespace std;


/*
调度算法：FCFS
内存分配：可变分区策略+最佳适应算法
*/


/*进程控制块结构体*/
class PCB
{
public:
	int id;             //进程id
	int state;          //进程状态     -2创建， -1就绪， 0运行， 1阻塞

	int priority;       //优先级

	int needTime;       //运行完毕所需时间
	int arrivedTime;    //已运行时间

	int sliceTime;      //时间片时间 初始为5

	int memorySize;     //内存大小
	int memoryStart;    //内存起始
	PCB* next;
};

/*进程队列*/
PCB* CreateTask;      //创建
PCB* ReadyTask;       //就绪
PCB* RunningTask;     //运行
PCB* BlockTask;       //阻塞

/*进程id*/
int id = 1;

/*空闲分区表*/
class Table
{
public:
	int id;           //分区号,从0开始
	int size;         //分区大小
	int address;      //分区始址
	int state = 0;    //状态:0空闲,1占用
};
Table table[5];

/*函数声明*/
void setWindowStyle();			//界面窗口
void ProcessControl();          //进程控制程序
void creatproc();           //创建进程
void killproc();           //撤销进程
void iostrartproc();            //阻塞进程
void iofinishproc();            //唤醒进程
void runProcess();              //运行进程
void scheduleProcess();         //进程调度
void FCFSProcess();				//先来先服务算法
void getBigPriorityProcess();   //将最大优先级的就绪进程调度到运行进程
void psproc();             //显示所有进程状态
void printProcess(PCB* test);   //显示单个进程状态
void mem();						//显示内存空间使用情况信息

int main()
{
	//setWindowStyle();

	CreateTask = NULL;
	RunningTask = NULL;
	ReadyTask = NULL;
	BlockTask = NULL;

	for (int i = 0; i < 5; i++) //空闲分区表始址为0，默认每个分区大小分别为5,6,7,8,9
	{
		//若创建进程的大小大于所有分区的空间，则创建进程失败，该进程信息存放到创建进程队列中
		table[i].id = i;
		table[i].size = 5 + i;
		table[i].address = i * 5;
	}

	cout << "********************************************************************************************************" << endl;
	cout << "*****************************************进程控制和内存分配模拟程序*************************************" << endl;
	cout << "********************************************************************************************************" << endl;

	while (1)
	{
		ProcessControl();
	}
	return 0;
}

void setWindowStyle() {//界面
	system("title 进程管理与内存分配模拟程序");
	system("color f0");
	system("mode con cols=105 lines=27");
}

/*显示内存空间使用情况信息:  显示内存空间的占用和空闲情况*/
void mem() {
	for (int i = 0;i < 5;i++)
	{
		cout << endl << endl;
		if (table[i].state == 0)
		{
			cout << "第" << i << "分区空闲\n" << "起始地址为：" << table[i].address << endl;
		}
		else
		{
			cout << "第" << i << "分区被占用\n" << "起始地址为：" << table[i].address << endl;
		}
	}
}

/*进程控制程序：每执行一次，当前运行进程时间片减一，创建进程不占当前执行进程时间*/
void ProcessControl()
{
	int select;
	cout << endl;
	cout << "-----------1.创建进程-------------------" << endl;
	cout << "-----------2.阻塞进程-------------------" << endl;
	cout << "-----------3.唤醒进程-------------------" << endl;
	cout << "-----------4.终止进程-------------------" << endl;
	cout << "-----------5.无操作---------------------" << endl;
	cout << "-----------6.内存情况-------------------" << endl;
	cout << "-----------7.显示所有进程---------------" << endl;
	cout << "-----------8.退出-----------------------" << endl;
	cout << "请输入你的选择:";

	do
	{
		cin >> select;
	} while (select < 1 && select>8);

	switch (select)
	{
	case 1:
		creatproc();
		break;
	case 2:
		iostrartproc();
		break;
	case 3:
		iofinishproc();
		break;
	case 4:
		killproc();
		break;
	case 5:
		break;
	case 6:
		mem();
		break;
	case 7:
		psproc();
		break;
	case 8:
		cout << endl << "*****************************************************结束***********************************************" << endl;
		exit(0);
		break;
	default:
		return;
	}
	runProcess();
}

/*创建进程   将已分配内存的进程添加到就绪队列的队尾*/
void creatproc()
{
	cout << endl << endl << "创建进程开始" << endl;

	if (CreateTask == NULL)  //判断创建队列是否为空
	{
		CreateTask = (PCB*)malloc(sizeof(PCB));

		CreateTask->id = id++;

		cout << "进程号:";
		cin >> CreateTask->priority;

		cout << "进程运行需要的时间:";
		cin >> CreateTask->needTime;

		cout << "进程需要的内存:";
		cin >> CreateTask->memorySize;

		CreateTask->arrivedTime = 0;
		CreateTask->state = -2;
		CreateTask->sliceTime = 0;
		CreateTask->next = NULL;
	}
	else
	{
		PCB* test = CreateTask;
		while (test->next != NULL)
		{
			test = test->next;
		}
		test->next = (PCB*)malloc(sizeof(PCB));

		test->next->id = id++;

		cout << "进程号:";
		cin >> test->next->priority;

		cout << "进程运行需要的时间:";
		cin >> test->next->needTime;

		cout << "进程需要的内存:";
		cin >> test->next->memorySize;

		test->next->arrivedTime = 0;
		test->next->state = -2;
		test->next->next = NULL;
		test->next->sliceTime = 0;
		test = test->next;
	}

	PCB* test = CreateTask;
	while (test != NULL)
	{
		if (test->state == -2)
		{
			for (int i = 0; i < 5; i++)
			{
				if (table[i].state == 0 && test->memorySize <= table[i].size)
				{
					test->memoryStart = table[i].address;
					test->state = -1;
					table[i].state = 1;

					break;
				}
			}
		}
		if (test->state == -1)
		{
			if (test != NULL)
			{
				int prio = 1;
				if (ReadyTask == NULL) //判断就绪队列是否为空
				{
					ReadyTask = (PCB*)malloc(sizeof(PCB));
					ReadyTask->id = test->id;
					ReadyTask->priority = test->priority;
					ReadyTask->needTime = test->needTime;
					ReadyTask->memorySize = test->memorySize;
					ReadyTask->memoryStart = test->memoryStart;
					ReadyTask->arrivedTime = 0;
					ReadyTask->state = -1;
					ReadyTask->sliceTime = 0;
					ReadyTask->next = NULL;
				}
				else
				{
					PCB* test1 = ReadyTask;
					while (test1->next != NULL)
					{
						test1 = test1->next;
					}
					test1->next = (PCB*)malloc(sizeof(PCB));
					test1->next->id = test->id;
					test1->next->priority = test->priority;
					test1->next->needTime = test->needTime;
					test1->next->memorySize = test->memorySize;
					test1->next->memoryStart = test->memoryStart;
					test1->next->arrivedTime = 0;
					test1->next->state = -1;
					test1->next->next = NULL;
					test1->next->sliceTime = 0;
					test1 = test1->next;
				}
				if (test == CreateTask)
				{
					CreateTask = test->next;
				}
				else
				{
					PCB* test1 = CreateTask;
					while (test1->next->state != -1)
					{
						test1 = test1->next;
					}
					test1->next = test->next;
				}
			}
		}
		test = test->next;
	}

	cout << endl;
}

/*终止进程*/
void killproc()
{
	//撤销运行进程
	char select;
	cout << endl << "  终止创建进程输入A/a\n  终止运行进程输入B/b\n  终止就绪进程输入C/c\n  终止阻塞进程输入D/d   ：";
	do
	{
		select = getchar();
	} while (select != 'A' && select != 'a' && select != 'B' && select != 'b' && select != 'C' && select != 'c' && select != 'D' && select != 'd');

	//撤销创建进程
	if (select == 'A' || select == 'a')//进行撤销
	{
		if (CreateTask == NULL)
		{
			cout << "无创建进程" << endl;
		}
		else
		{
			PCB* test = CreateTask;
			while (test != NULL) //循环输出处于创建队列的进程信息
			{
				cout << endl << "     进程名     存储地址     需要时间     已用时间     剩余时间片     进程状态" << endl;
				cout << "        " << test->id;
				cout << "          " << test->memoryStart;
				cout << "           " << test->needTime;
				cout << "           " << test->arrivedTime;
				cout << "             " << test->sliceTime;
				cout << "             " << test->state;
				cout << endl;

				cout << "是否撤销本进程（撤销Y/y  不撤销N/n）：";
				do
				{
					select = getchar();
				} while (select != 'y' && select != 'n' && select != 'Y' && select != 'N');

				if (select == 'y' || select == 'Y')  //选择撤销该进程
				{
					//从进程队列删除撤销进程
					if (CreateTask == test)     //判断是否为队首
					{
						CreateTask = test->next;
					}
					else    //撤销进程非队首
					{
						PCB* test1 = CreateTask;
						while (test1->next != test)
						{
							test1 = test1->next;
						}
						test1->next = test->next;
					}
					free(test);
					scheduleProcess();
					return;
				}
				test = test->next;
			}
		}
	}
	//撤销运行进程
	if (select == 'B' || select == 'b') //进行撤销
	{
		if (RunningTask == NULL)
		{
			cout << "无运行进程" << endl;
		}
		else
		{
			for (int i = 0; i < 5; i++)
			{
				if (RunningTask->memoryStart == table[i].address)
				{
					table[i].state = 0;
				}
			}
			free(RunningTask);
			RunningTask = NULL;
			scheduleProcess();
			return;
		}
	}
	//撤销就绪进程
	if (select == 'C' || select == 'c')//选择撤销
	{
		if (ReadyTask == NULL)
		{
			cout << "无就绪进程" << endl;
		}
		else
		{
			PCB* test = ReadyTask;
			while (test != NULL) //循环输出阻塞进程信息
			{
				cout << endl << "     进程名     存储地址     需要时间     已用时间     剩余时间片     进程状态" << endl;
				cout << "        " << test->id;
				cout << "          " << test->memoryStart;
				cout << "           " << test->needTime;
				cout << "           " << test->arrivedTime;
				cout << "             " << test->sliceTime;
				cout << "             " << test->state;
				cout << endl;

				cout << "是否撤销本进程（撤销Y/y  不撤销N/n） ：";
				do
				{
					select = getchar();
				} while (select != 'y' && select != 'n' && select != 'Y' && select != 'N');
				if (select == 'y' || select == 'Y')  //选择撤销该进程
				{
					//从进程队列删除撤销进程
					if (ReadyTask == test)     //判断是否为队首
					{
						ReadyTask = test->next;
					}
					else    //撤销进程非队首
					{
						PCB* test2 = ReadyTask;
						while (test2->next != test)
						{
							test2 = test2->next;
						}
						test2->next = test->next;
					}
					for (int i = 0; i < 5; i++)
					{
						if (test->memoryStart == table[i].address)
						{
							table[i].state = 0;
						}
					}
					free(test);
					scheduleProcess();
					return;
				}
				test = test->next;
			}
		}
	}
	//撤销阻塞进程
	if (select == 'D' || select == 'd')//选择撤销
	{
		if (BlockTask == NULL)
		{
			cout << "无阻塞进程" << endl;
		}
		else
		{
			PCB* test = BlockTask;
			while (test != NULL) //循环输出阻塞进程信息
			{
				cout << endl << "     进程名     存储地址     需要时间     已用时间     剩余时间片     进程状态" << endl;
				cout << "        " << test->id;
				cout << "          " << test->memoryStart;
				cout << "           " << test->needTime;
				cout << "           " << test->arrivedTime;
				cout << "             " << test->sliceTime;
				cout << "             " << test->state;
				cout << endl;

				cout << "是否撤销本进程（撤销Y/y  不撤销N/n） ：";
				do
				{
					select = getchar();
				} while (select != 'y' && select != 'n' && select != 'Y' && select != 'N');
				if (select == 'y' || select == 'Y')  //选择撤销该进程
				{
					//从进程队列删除撤销进程
					if (BlockTask == test)     //判断是否为队首
					{
						BlockTask = test->next;
					}
					else    //撤销进程非队首
					{
						PCB* test3 = BlockTask;
						while (test3->next != test)
						{
							test3 = test3->next;
						}
						test3->next = test->next;
					}
					for (int i = 0; i < 5; i++)
					{
						if (test->memoryStart == table[i].address)
						{
							table[i].state = 0;
						}
					}
					free(test);
					scheduleProcess();
					return;
				}
				test = test->next;
			}
		}

	}

}

/*阻塞进程程序*/
void iostrartproc()
{
	if (RunningTask == NULL)  //判断当前有无运行进程
	{
		cout << "无运行进程" << endl;
		return;
	}
	RunningTask->state = 1;    //阻塞进程状态默认为1，将进程放入阻塞队列由runProcess()实现
}

/*唤醒程序，按阻塞顺序FCFS唤醒先进入队列的进程*/
void iofinishproc()
{
	if (BlockTask == NULL) //判断当前有无阻塞进程
	{
		cout << "无阻塞进程" << endl;
		return;
	}
	int max = -100;
	PCB* test = BlockTask;
	max = test->priority;
	if (max == BlockTask->priority)     //判断当前要唤醒的进程是否为队首
	{
		//将进程放入就绪队列中
		if (ReadyTask == NULL)//判断就绪队列是否为空
		{
			ReadyTask = BlockTask;
			ReadyTask->state = 0;
			BlockTask = BlockTask->next;
			ReadyTask->next = NULL;
		}
		else  //放到就绪队列队尾
		{
			PCB* test2 = ReadyTask;
			while (test2->next != NULL)
			{
				test2 = test2->next;
			}
			test2->next = BlockTask;
			test2->next->state = -1;
			test2->next->next = NULL;
			BlockTask = BlockTask->next;
		}
	}
	scheduleProcess();
}

/*进程运行：运行一次时间片时间减1，进程已运行时间加1*/
void runProcess()
{
	if (RunningTask != NULL)
	{
		cout << "进程运行中" << endl;
		RunningTask->arrivedTime += 1;
		RunningTask->sliceTime -= 1;

		if (RunningTask->arrivedTime == RunningTask->needTime) //当运行进程完成
		{
			cout << "进程运行结束" << endl;
			printProcess(RunningTask);
			cout << "进程调度" << endl;
			for (int i = 0; i < 5; i++)
			{
				if (RunningTask->memoryStart == table[i].address)
				{
					table[i].state = 0;
				}
			}
			free(RunningTask);
			RunningTask = NULL;
			scheduleProcess();
		}
		else if (RunningTask->sliceTime == 0)    //当运行进程时间片用完
		{
			///改变进程优先级
			//将运行完进程放回就绪进程
			if (ReadyTask == NULL)
			{
				ReadyTask = RunningTask;
				ReadyTask->state = -1;
			}
			else
			{
				PCB* test = ReadyTask;
				int num = 1;
				while (test->next != NULL)
				{
					num++; //计算就绪进程的数量
					test = test->next;
				}
				test = ReadyTask;
				test->priority += num;
				while (test->next != NULL)
				{
					test = test->next;
					test->priority += 1;
				}
				test->next = RunningTask;
				test->next->state = -1;
				test->next->next = NULL;
			}
			RunningTask = NULL;
			cout << "时间片用完，进程调度" << endl;
			scheduleProcess();
		}
		else if (RunningTask->state > 0)    //当运行进程被阻塞
		{
			//将被阻塞进程放入阻塞进程
			if (BlockTask == NULL)
			{
				BlockTask = RunningTask;
				BlockTask->state = 1;
				BlockTask->next = NULL;
			}
			else
			{
				PCB* test = BlockTask;
				while (test->next != NULL)
				{
					test = test->next;
				}
				test->next = RunningTask;
				test->next->state = 1;
				test->next->next = NULL;
			}
			RunningTask = NULL;
			cout << "运行进程被阻塞，进程调度" << endl;
			scheduleProcess();
		}
	}
	else
	{
		cout << "无运行进程，进程调度" << endl;
		scheduleProcess();
	}
}

/*进程调度*/
void scheduleProcess()
{
	if (RunningTask == NULL || RunningTask->sliceTime == 0 || RunningTask->needTime == RunningTask->arrivedTime || RunningTask->state > 0)    //判断是否符合切换运行进程条件
	{
		cout << "进程调度" << endl;
		if (ReadyTask != NULL)  //判断有无就绪进程
		{
			if (RunningTask == NULL || RunningTask->sliceTime == 0 || RunningTask->needTime == RunningTask->arrivedTime || RunningTask->state > 0)
			{
				//getBigPriorityProcess();
				FCFSProcess();
			}
			else //运行进程队列不需切换进程但进入
			{
				cout << "进程调度出现错误" << endl;
			}
		}
		else //无就绪进程
		{
			cout << "无就绪进程可供调度" << endl;
		}
	}
	else
	{
		cout << "进入进程调度错误" << endl;
	}
}

/*最大优先级的就绪进程调度到运行进程*/
void getBigPriorityProcess()
{
	int max = -100;
	PCB* test = ReadyTask;
	while (test != NULL)
	{
		if (max < test->priority)
		{
			max = test->priority;
		}
		test = test->next;
	}
	if (max == ReadyTask->priority)     //判断是否为队首
	{
		RunningTask = ReadyTask;
		RunningTask->state = 0;
		ReadyTask = ReadyTask->next;
		RunningTask->next = NULL;
		RunningTask->sliceTime = 5;
	}
	else
	{
		test = ReadyTask;
		while (test->next != NULL)
		{
			if (test->next->priority == max)
			{
				RunningTask = test->next;
				RunningTask->state = 0;
				test->next = test->next->next;
				RunningTask->next = NULL;
				RunningTask->sliceTime = 5;
			}
			break;
		}
	}
}

//先来先服务算法
void FCFSProcess()
{
	int max = -100;
	PCB* test = ReadyTask;
	if(test==NULL)
	{
		cout << "就绪队列为空！" << endl;
	}
	RunningTask = ReadyTask;
	RunningTask->state = 0;
	ReadyTask = ReadyTask->next;
	RunningTask->next = NULL;
	RunningTask->sliceTime = 5;
}

/*显示所有进程状态*/
void psproc()
{
	cout << endl << "***********************************创建进程*************************************" << endl;
	if (CreateTask != NULL)
	{
		printProcess(CreateTask);
	}
	cout << endl << "***********************************运行进程*************************************" << endl;
	if (RunningTask != NULL)
	{
		printProcess(RunningTask);
	}
	cout << endl << "***********************************就绪进程*************************************" << endl;
	if (ReadyTask != NULL)
	{
		printProcess(ReadyTask);
	}
	cout << endl << "***********************************阻塞进程*************************************" << endl;
	if (BlockTask != NULL)
	{
		printProcess(BlockTask);
	}
}

/*显示单个进程状态*/
void printProcess(PCB* test)
{
	cout << endl << "     进程名     存储地址     需要时间     已用时间     剩余时间片     进程状态" << endl;
	while (test != NULL)
	{
		cout << "        " << test->id;
		cout << "          " << test->memoryStart;
		cout << "           " << test->needTime;
		cout << "           " << test->arrivedTime;
		cout << "             " << test->sliceTime;
		cout << "             " << test->state;
		cout << endl;
		test = test->next;
	}
}
